<template> 


    <div>
        <div class="row card-container">
            <div class="col user-card" v-for="user in users" :key="user.userId">
                <div class="user-info">
                
                         <div class="user-image">
                            <img :src="require('@/assets/a01.png')" alt="User image" class="user-img" />
                        </div>

        		<div class="user-name"><a :href="'#user/' +  user.userId"  target="_blank" class="user-link">{{ user.username }}</a></div>
		  	        		<div class="user-detail">{{ user.email }}</div>
	        		<div class="user-detail">{{ user.password }}</div>
	        		<div class="user-detail">{{ user.createdDate }}</div>
	  
                </div>
            </div>
        </div>
    </div>
</template>
  
<script>

export default {
    components: {
    },
    props: {
        users: Array,
    },

    methods: {

    },
};
</script>
  
<style scoped>
.card-container {
    display: flex;
    column-gap: 15px;
    flex-wrap: wrap;
    margin: 5px;

}

.card {
    max-width: 230px;

}

.user-picture-view {
    margin-bottom: 15px;
    /* Separate each row from the content below */
}

.user-card {
    max-width: 250px;
    min-width: 250px;
    border-radius: 30px;
    padding: 0px;
    margin-bottom: 25px;
    /* Separate each card */
}

.user-image {
	width: 250px;
	height: 200px;
	border-radius: 4px;
}

.user-info {
    margin-top: 0px;
}

.user-name {
    font-weight: bold;
    font-size: 16px;
    margin-bottom: 2px;
    line-height: 1.2;
}

.user-details p {
    margin-top: 0px;
    text-align: left;
}

.user-link {
    display: inline;
    margin-top: 5px;
    color: #1890ff;
}

.user-image {
	height: 200px;

}

.user-img {
  width: 250px;
  height: 200px;
  object-fit: cover;
  border-radius: 15px;
}

</style>
  
